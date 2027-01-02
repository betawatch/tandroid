// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f67 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ x57(f67 f67Var, Context context, byte b) {
        this.a = b;
        this.b = f67Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        f67 f67Var = this.b;
        switch (b) {
            case 0:
                f67Var.g0.a(false);
                pm.h3(new x57(f67Var, context, (byte) 1));
                break;
            default:
                if (pm.G1(context)) {
                    new gn8(43, f67Var.g0.J, context).show();
                    break;
                }
                break;
        }
    }
}
