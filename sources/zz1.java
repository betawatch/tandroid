// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zz1 extends kf8 {
    public final /* synthetic */ vp6 a;
    public final /* synthetic */ f12 b;

    public zz1(f12 f12Var, vp6 vp6Var) {
        this.b = f12Var;
        this.a = vp6Var;
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, final boolean z, final int i2, int i3, final boolean z2) {
        f12 f12Var = this.b;
        f12Var.x4 = true;
        if (f12Var.g3 == null) {
            return;
        }
        final vp6 vp6Var = this.a;
        vp6Var.s = bmfVar;
        sk.X(f12Var.Q2, 0L, f12Var.e0() + 1, new xjf() { // from class: yz1
            @Override // xjf
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, vp6Var);
                zz1.this.b.g3.T1(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
