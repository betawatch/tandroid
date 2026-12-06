// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ w97(ga7 ga7Var, Context context, byte b) {
        this.a = b;
        this.b = ga7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        ga7 ga7Var = this.b;
        switch (b) {
            case 0:
                ga7Var.d0.a(false);
                ul.e3(new w97(ga7Var, context, (byte) 1));
                break;
            default:
                if (ul.E1(context)) {
                    new tr8(43, ga7Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
