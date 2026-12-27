// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class z82 extends ss8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public z82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // ss8, ys8
    public final int D(int i, die dieVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        p82 p82Var = chatAttachAlertPhotoLayout.N;
        p82 p82Var2 = chatAttachAlertPhotoLayout.T;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        if (s42Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < s42Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            f17 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null && !chatAttachAlertPhotoLayout.o0(x0)) {
                if (ChatAttachAlertPhotoLayout.V1.size() + 1 <= chatAttachAlertPhotoLayout.E0()) {
                    int f0 = chatAttachAlertPhotoLayout.f0(x0, -1);
                    if (f0 == -1) {
                        f0 = ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
                        z = true;
                    } else {
                        x0.s = null;
                        z = false;
                    }
                    x0.s = dieVar;
                    int childCount = p82Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = p82Var2.getChildAt(i2);
                        if (!(childAt instanceof un8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((s42Var.n1 instanceof qx1) && s42Var.a3) {
                            ((un8) childAt).e(f0, z, false);
                        } else {
                            ((un8) childAt).e(-1, z, false);
                        }
                    }
                    int childCount2 = p82Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = p82Var.getChildAt(i3);
                        if (!(childAt2 instanceof un8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((s42Var.n1 instanceof qx1) && s42Var.a3) {
                            ((un8) childAt2).e(f0, z, false);
                        } else {
                            ((un8) childAt2).e(-1, z, false);
                        }
                    }
                    s42Var.m1(z ? 1 : 2);
                    return f0;
                }
            }
        }
        return -1;
    }

    @Override // ss8, ys8
    public final int G() {
        return ChatAttachAlertPhotoLayout.V1.size();
    }

    @Override // ss8, ys8
    public final boolean O() {
        s42 s42Var = this.a.d;
        return s42Var != null && s42Var.r1;
    }

    @Override // ss8, ys8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        f17 x0 = this.a.x0(i);
        if (x0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
    }

    @Override // ss8, ys8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.W1;
    }

    @Override // ss8, ys8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.a.X0();
    }

    @Override // ss8, ys8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.V1;
    }

    @Override // ss8, ys8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        f17 x0 = this.a.x0(i);
        return x0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(x0.C));
    }
}
