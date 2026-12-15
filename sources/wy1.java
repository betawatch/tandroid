// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wy1 extends bd7 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wy1(Object obj, Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // bd7
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                break;
            default:
                b32 b32Var = (b32) obj;
                d22 d22Var = b32Var.R1;
                b32Var.W1 = j;
                d22Var.setEffect(j);
                break;
        }
    }
}
