// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wic extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gjc b;

    public /* synthetic */ wic(gjc gjcVar, byte b) {
        this.a = b;
        this.b = gjcVar;
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ox3 ox3Var;
        byte b = this.a;
        gjc gjcVar = this.b;
        switch (b) {
            case 0:
                gjcVar.H0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ox3Var = gjcVar.l1) != null) {
                    ox3Var.f(i, i2);
                    gjcVar.G0();
                    break;
                }
                break;
        }
    }
}
