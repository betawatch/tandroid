// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xi4 extends zm4 {
    public final /* synthetic */ byte b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xi4(byte b, Context context, Object obj) {
        super(context, null);
        this.b0 = b;
        this.c0 = obj;
    }

    @Override // zm4
    public final int getAdditionalHeight() {
        y67 y67Var;
        switch (this.b0) {
            case 2:
                k89 k89Var = (k89) this.c0;
                if (k89Var.L.isEmpty() || (y67Var = k89Var.N) == null) {
                    return 0;
                }
                return pm.M(8.0f) + y67Var.getMeasuredHeight();
            default:
                return super.getAdditionalHeight();
        }
    }

    @Override // zm4
    public final int getColumnsCount() {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                return ((hj4) obj).s;
            case 1:
                return ((hj4) ((st) obj).e).s;
            default:
                return super.getColumnsCount();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi4(k89 k89Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.b0 = (byte) 2;
        this.c0 = k89Var;
    }
}
