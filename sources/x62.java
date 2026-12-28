// default package

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class x62 extends ag9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public x62(xnf xnfVar) {
        this.a = (byte) 1;
        this.c = xnfVar;
        this.b = false;
    }

    @Override // ag9
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 0:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    td5 td5Var = chatAttachAlertPhotoLayout.d1;
                    if (td5Var == null || (td5Var.e == 0 && (b = td5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        break;
                    }
                }
                break;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((xnf) obj).g();
                    break;
                }
                break;
            default:
                xhb xhbVar = (xhb) obj;
                kf9 kf9Var = xhbVar.f;
                if (i == 1) {
                    cib cibVar = xhbVar.d0;
                    int i2 = cib.W1;
                    if (cibVar.d && xhbVar.y != null) {
                        cibVar.B0();
                    }
                }
                if (i == 0) {
                    xhbVar.W = !kf9Var.canScrollVertically(-1);
                    kf9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                xhbVar.Q = z;
                break;
        }
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                v22 v22Var = chatAttachAlertPhotoLayout.d;
                q62 q62Var = chatAttachAlertPhotoLayout.T;
                if (q62Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.C0()) {
                    v22Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (chatAttachAlertPhotoLayout.V.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = v22Var.V0;
                        if (z != z2) {
                            this.b = z2;
                            chatAttachAlertPhotoLayout.g0(z2 ? 1.0f : 0.0f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.J1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        q62Var.getFastScroll().setAlpha(0.0f);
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
                xhb xhbVar = (xhb) obj;
                cib cibVar = xhbVar.d0;
                kf9 kf9Var = xhbVar.f;
                boolean canScrollVertically = kf9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    xhbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                xhbVar.e.invalidate();
                int i3 = cib.W1;
                cibVar.b.invalidate();
                if (xhbVar.a == 6 && kf9Var.getChildCount() > 0 && RecyclerView.U(kf9Var.getChildAt(0)) >= gj7.w1(cibVar.a).S1().L.size()) {
                    gj7.w1(cibVar.a).S1().R();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x62(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
