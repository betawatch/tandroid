// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class w52 extends ye8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public w52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // ye8, ef8
    public final int D(int i, fhc fhcVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        o52 o52Var = chatAttachAlertPhotoLayout.r;
        o52 o52Var2 = chatAttachAlertPhotoLayout.F;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (s12Var.P3 < 0 || ChatAttachAlertPhotoLayout.v1.size() < s12Var.P3 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.t1;
            rp6 c0 = chatAttachAlertPhotoLayout.c0(i);
            if (c0 != null && !chatAttachAlertPhotoLayout.X(c0)) {
                if (ChatAttachAlertPhotoLayout.v1.size() + 1 <= chatAttachAlertPhotoLayout.h0()) {
                    int Q = chatAttachAlertPhotoLayout.Q(c0, -1);
                    if (Q == -1) {
                        Q = ChatAttachAlertPhotoLayout.w1.indexOf(Integer.valueOf(c0.C));
                        z = true;
                    } else {
                        c0.s = null;
                        z = false;
                    }
                    c0.s = fhcVar;
                    int childCount = o52Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = o52Var2.getChildAt(i2);
                        if (!(childAt instanceof ba8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                            ((ba8) childAt).b(Q, z, false);
                        } else {
                            ((ba8) childAt).b(-1, z, false);
                        }
                    }
                    int childCount2 = o52Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = o52Var.getChildAt(i3);
                        if (!(childAt2 instanceof ba8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                            ((ba8) childAt2).b(Q, z, false);
                        } else {
                            ((ba8) childAt2).b(-1, z, false);
                        }
                    }
                    s12Var.G1(z ? 1 : 2);
                    return Q;
                }
            }
        }
        return -1;
    }

    @Override // ye8, ef8
    public final int G() {
        return ChatAttachAlertPhotoLayout.v1.size();
    }

    @Override // ye8, ef8
    public final boolean O() {
        s12 s12Var = this.a.b;
        return s12Var != null && s12Var.c2;
    }

    @Override // ye8, ef8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        rp6 c0 = this.a.c0(i);
        if (c0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.w1.indexOf(Integer.valueOf(c0.C));
    }

    @Override // ye8, ef8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.w1;
    }

    @Override // ye8, ef8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        this.a.y0();
    }

    @Override // ye8, ef8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.v1;
    }

    @Override // ye8, ef8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        rp6 c0 = this.a.c0(i);
        return c0 != null && ChatAttachAlertPhotoLayout.v1.containsKey(Integer.valueOf(c0.C));
    }
}
