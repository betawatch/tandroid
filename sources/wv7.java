// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv7 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ave d;
    public final /* synthetic */ vv7 e;

    public /* synthetic */ wv7(Context context, int i, ave aveVar, vv7 vv7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = aveVar;
        this.e = vv7Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        vv7 vv7Var = this.e;
        switch (b) {
            case 0:
                d41 j = vv7Var.j();
                ww7.w(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                d41 j2 = vv7Var.j();
                ww7.w(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
