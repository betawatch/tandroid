// default package

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class w82 extends go9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public w82(wve wveVar) {
        this.a = (byte) 1;
        this.c = wveVar;
        this.b = false;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 0:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    vh5 vh5Var = chatAttachAlertPhotoLayout.d1;
                    if (vh5Var == null || (vh5Var.e == 0 && (b = vh5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        break;
                    }
                }
                break;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((wve) obj).g();
                    break;
                }
                break;
            default:
                lsb lsbVar = (lsb) obj;
                pn9 pn9Var = lsbVar.f;
                if (i == 1) {
                    qsb qsbVar = lsbVar.d0;
                    int i2 = qsb.W1;
                    if (qsbVar.d && lsbVar.y != null) {
                        qsbVar.B0();
                    }
                }
                if (i == 0) {
                    lsbVar.W = !pn9Var.canScrollVertically(-1);
                    pn9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                lsbVar.Q = z;
                break;
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                s42 s42Var = chatAttachAlertPhotoLayout.d;
                p82 p82Var = chatAttachAlertPhotoLayout.T;
                if (p82Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.C0()) {
                    s42Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (chatAttachAlertPhotoLayout.V.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = s42Var.V0;
                        if (z != z2) {
                            this.b = z2;
                            chatAttachAlertPhotoLayout.g0(z2 ? 1.0f : 0.0f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.J1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        p82Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.m0();
                        break;
                    }
                }
                break;
            case 1:
                if (i != 0 || i2 != 0) {
                    this.b = true;
                    break;
                }
            default:
                lsb lsbVar = (lsb) obj;
                qsb qsbVar = lsbVar.d0;
                pn9 pn9Var = lsbVar.f;
                boolean canScrollVertically = pn9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    lsbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                lsbVar.e.invalidate();
                int i3 = qsb.W1;
                qsbVar.b.invalidate();
                if (lsbVar.a == 6 && pn9Var.getChildCount() > 0 && RecyclerView.U(pn9Var.getChildAt(0)) >= wp7.w1(qsbVar.a).S1().L.size()) {
                    wp7.w1(qsbVar.a).S1().R();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ w82(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
