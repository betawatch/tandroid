// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yj4 implements my8 {
    public final /* synthetic */ byte a;
    public final v9 b;

    public /* synthetic */ yj4(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override // ny8
    public final Object get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                xi4 xi4Var = (xi4) v9Var.a;
                xi4Var.getClass();
                a9a a9aVar = a9a.a;
                return a9a.a(xi4Var);
            default:
                return new jc6((Context) v9Var.a);
        }
    }
}
