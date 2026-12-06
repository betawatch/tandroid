// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vy1 extends kb7 {
    public final /* synthetic */ byte E0;
    public final /* synthetic */ Object F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vy1(Object obj, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override // kb7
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
