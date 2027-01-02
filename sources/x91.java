// default package

import android.animation.ObjectAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x91 extends p89 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public x91(nzf nzfVar) {
        this.a = (byte) 3;
        this.c = nzfVar;
        this.b = false;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 1:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    f95 f95Var = chatAttachAlertPhotoLayout.d1;
                    if (f95Var == null || (f95Var.e == 0 && (b = f95Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        break;
                    }
                }
                break;
            case 3:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((nzf) obj).g();
                    break;
                }
                break;
            case 4:
                e7b e7bVar = (e7b) obj;
                a89 a89Var = e7bVar.f;
                if (i == 1) {
                    j7b j7bVar = e7bVar.d0;
                    int i2 = j7b.W1;
                    if (j7bVar.d && e7bVar.y != null) {
                        j7bVar.B0();
                    }
                }
                if (i == 0) {
                    e7bVar.W = !a89Var.canScrollVertically(-1);
                    a89Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                e7bVar.Q = z;
                break;
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                fa1 fa1Var = (fa1) obj;
                ArrayList arrayList = fa1Var.x;
                int K0 = fa1Var.b.K0();
                int abs = K0 == -1 ? 0 : Math.abs(fa1Var.b.M0() - K0) + 1;
                if (abs > 0) {
                    int size = fa1Var.c.j3.H.size();
                    if (!fa1Var.I && !fa1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                        pm.h3(new k11(this, (ca1) b50.g(1, arrayList), (byte) 9));
                    }
                }
                if (i2 != 0 && this.b) {
                    fa1Var.f.e(i2 < 0, true);
                }
                this.b = true;
                break;
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                f12 f12Var = chatAttachAlertPhotoLayout.d;
                a52 a52Var = chatAttachAlertPhotoLayout.T;
                if (a52Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.C0()) {
                    f12Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (chatAttachAlertPhotoLayout.V.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = f12Var.V0;
                        if (z != z2) {
                            this.b = z2;
                            chatAttachAlertPhotoLayout.g0(z2 ? 1.0f : 0.0f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.J1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        a52Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.m0();
                        break;
                    }
                }
                break;
            case 2:
                v68 v68Var = (v68) obj;
                v68Var.h();
                if (v68Var.O == null) {
                    boolean z3 = this.b;
                    d78 d78Var = v68Var.t0;
                    eva evaVar = z3 ? d78Var.c : d78Var.b;
                    if (evaVar != null && v68Var.b()) {
                        evaVar.a();
                        break;
                    }
                } else if (v68Var.N != null && v68Var.b()) {
                    v68Var.N.r(false);
                    break;
                }
                break;
            case 3:
                if (i != 0 || i2 != 0) {
                    this.b = true;
                    break;
                }
            default:
                e7b e7bVar = (e7b) obj;
                j7b j7bVar = e7bVar.d0;
                a89 a89Var = e7bVar.f;
                boolean canScrollVertically = a89Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    e7bVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                e7bVar.e.invalidate();
                int i3 = j7b.W1;
                j7bVar.b.invalidate();
                if (e7bVar.a == 6 && a89Var.getChildCount() > 0 && RecyclerView.U(a89Var.getChildAt(0)) >= rd7.w1(j7bVar.a).S1().L.size()) {
                    rd7.w1(j7bVar.a).S1().R();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x91(v68 v68Var, int i) {
        this.a = (byte) 2;
        this.c = v68Var;
        this.b = i;
    }

    public /* synthetic */ x91(fq7 fq7Var, byte b) {
        this.a = b;
        this.c = fq7Var;
    }
}
