// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xf1 extends bg1 {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ ai9 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf1(yf1 yf1Var, Activity activity, k0c k0cVar) {
        super(activity, k0cVar);
        this.M = yf1Var;
        this.a = true;
    }

    @Override // bg1
    public final String getUsernameEditable() {
        byte b = this.L;
        ai9 ai9Var = this.M;
        switch (b) {
            case 0:
                return ((yf1) ai9Var).c.r;
            default:
                n7 n7Var = ((rb2) ai9Var).c.i3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf1(rb2 rb2Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.M = rb2Var;
    }
}
