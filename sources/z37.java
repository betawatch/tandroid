// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class z37 implements h47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i47 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z37(i47 i47Var, Object obj, byte b) {
        this.a = b;
        this.b = i47Var;
        this.c = obj;
    }

    @Override // h47
    public final void a(p27 p27Var) {
        byte b = this.a;
        Object obj = this.c;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                q37 q37Var = i47Var.j;
                q37Var.t();
                ((bp2) obj).e(q37Var.t);
                break;
            default:
                String str = ((gy6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    ood.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    q37 q37Var2 = i47Var.j;
                    q37Var2.t();
                    po8 po8Var = q37Var2.t;
                    if (po8Var.m0(17)) {
                        o0c y0 = po8Var.y0();
                        n0c n0cVar = new n0c();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, n0cVar, 0L).b.a, str)) {
                                po8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        ood.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
