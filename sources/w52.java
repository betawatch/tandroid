// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class w52 extends gg8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public w52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // gg8, mg8
    public final int D(int i, nic nicVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        n52 n52Var = chatAttachAlertPhotoLayout.r;
        n52 n52Var2 = chatAttachAlertPhotoLayout.F;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (s12Var.P3 < 0 || ChatAttachAlertPhotoLayout.z1.size() < s12Var.P3 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.x1;
            uq6 e0 = chatAttachAlertPhotoLayout.e0(i);
            if (e0 != null && !chatAttachAlertPhotoLayout.Z(e0)) {
                if (ChatAttachAlertPhotoLayout.z1.size() + 1 <= chatAttachAlertPhotoLayout.j0()) {
                    int Q = chatAttachAlertPhotoLayout.Q(e0, -1);
                    if (Q == -1) {
                        Q = ChatAttachAlertPhotoLayout.A1.indexOf(Integer.valueOf(e0.C));
                        z = true;
                    } else {
                        e0.s = null;
                        z = false;
                    }
                    e0.s = nicVar;
                    int childCount = n52Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = n52Var2.getChildAt(i2);
                        if (!(childAt instanceof ib8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                            ((ib8) childAt).b(Q, z, false);
                        } else {
                            ((ib8) childAt).b(-1, z, false);
                        }
                    }
                    int childCount2 = n52Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = n52Var.getChildAt(i3);
                        if (!(childAt2 instanceof ib8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                            ((ib8) childAt2).b(Q, z, false);
                        } else {
                            ((ib8) childAt2).b(-1, z, false);
                        }
                    }
                    s12Var.G1(z ? 1 : 2);
                    return Q;
                }
            }
        }
        return -1;
    }

    @Override // gg8, mg8
    public final int G() {
        return ChatAttachAlertPhotoLayout.z1.size();
    }

    @Override // gg8, mg8
    public final boolean O() {
        s12 s12Var = this.a.b;
        return s12Var != null && s12Var.c2;
    }

    @Override // gg8, mg8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        uq6 e0 = this.a.e0(i);
        if (e0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.A1.indexOf(Integer.valueOf(e0.C));
    }

    @Override // gg8, mg8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.A1;
    }

    @Override // gg8, mg8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        this.a.z0();
    }

    @Override // gg8, mg8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.z1;
    }

    @Override // gg8, mg8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        uq6 e0 = this.a.e0(i);
        return e0 != null && ChatAttachAlertPhotoLayout.z1.containsKey(Integer.valueOf(e0.C));
    }
}
