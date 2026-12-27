// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class va7 implements db7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb7 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ va7(eb7 eb7Var, Object obj, byte b) {
        this.a = b;
        this.b = eb7Var;
        this.c = obj;
    }

    @Override // db7
    public final void a(l97 l97Var) {
        byte b = this.a;
        Object obj = this.c;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                ma7 ma7Var = eb7Var.j;
                ma7Var.t();
                ((lr2) obj).e(ma7Var.t);
                break;
            default:
                String str = ((f57) obj).a;
                if (TextUtils.isEmpty(str)) {
                    flf.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    ma7 ma7Var2 = eb7Var.j;
                    ma7Var2.t();
                    kw8 kw8Var = ma7Var2.t;
                    if (kw8Var.m0(17)) {
                        nud y0 = kw8Var.y0();
                        mud mudVar = new mud();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, mudVar, 0L).b.a, str)) {
                                kw8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        flf.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
