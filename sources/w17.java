// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class w17 implements f27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g27 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w17(g27 g27Var, Object obj, byte b) {
        this.a = b;
        this.b = g27Var;
        this.c = obj;
    }

    @Override // f27
    public final void a(l07 l07Var) {
        byte b = this.a;
        Object obj = this.c;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                n17 n17Var = g27Var.j;
                n17Var.t();
                ((kn2) obj).e(n17Var.t);
                break;
            default:
                String str = ((fw6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    log.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    n17 n17Var2 = g27Var.j;
                    n17Var2.t();
                    yl8 yl8Var = n17Var2.t;
                    if (yl8Var.m0(17)) {
                        zye y0 = yl8Var.y0();
                        yye yyeVar = new yye();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, yyeVar, 0L).b.a, str)) {
                                yl8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        log.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
