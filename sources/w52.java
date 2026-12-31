// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class w52 extends ei8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public w52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // ei8, ki8
    public final int D(int i, bmf bmfVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        n52 n52Var = chatAttachAlertPhotoLayout.N;
        n52 n52Var2 = chatAttachAlertPhotoLayout.T;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (s12Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < s12Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            ds6 w0 = chatAttachAlertPhotoLayout.w0(i);
            if (w0 != null && !chatAttachAlertPhotoLayout.n0(w0)) {
                if (ChatAttachAlertPhotoLayout.V1.size() + 1 <= chatAttachAlertPhotoLayout.D0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(w0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(w0.C));
                        z = true;
                    } else {
                        w0.s = null;
                        z = false;
                    }
                    w0.s = bmfVar;
                    int childCount = n52Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = n52Var2.getChildAt(i2);
                        if (!(childAt instanceof id8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((s12Var.n1 instanceof wu1) && s12Var.a3) {
                            ((id8) childAt).e(e0, z, false);
                        } else {
                            ((id8) childAt).e(-1, z, false);
                        }
                    }
                    int childCount2 = n52Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = n52Var.getChildAt(i3);
                        if (!(childAt2 instanceof id8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((s12Var.n1 instanceof wu1) && s12Var.a3) {
                            ((id8) childAt2).e(e0, z, false);
                        } else {
                            ((id8) childAt2).e(-1, z, false);
                        }
                    }
                    s12Var.m1(z ? 1 : 2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override // ei8, ki8
    public final int G() {
        return ChatAttachAlertPhotoLayout.V1.size();
    }

    @Override // ei8, ki8
    public final boolean O() {
        s12 s12Var = this.a.d;
        return s12Var != null && s12Var.r1;
    }

    @Override // ei8, ki8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ds6 w0 = this.a.w0(i);
        if (w0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(w0.C));
    }

    @Override // ei8, ki8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.W1;
    }

    @Override // ei8, ki8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.a.X0();
    }

    @Override // ei8, ki8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.V1;
    }

    @Override // ei8, ki8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ds6 w0 = this.a.w0(i);
        return w0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(w0.C));
    }
}
