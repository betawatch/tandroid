// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vz1 extends ui7 {
    public final /* synthetic */ byte H0;
    public final /* synthetic */ Object I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vz1(Object obj, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override // ui7
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                d42 d42Var = (d42) obj;
                f32 f32Var = d42Var.U1;
                d42Var.Z1 = j;
                f32Var.setEffect(j);
                break;
        }
    }
}
