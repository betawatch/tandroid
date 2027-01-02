// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class wi9 implements nu3, yi9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u76 b;

    public /* synthetic */ wi9(u76 u76Var, byte b) {
        this.a = b;
        this.b = u76Var;
    }

    @Override // nu3
    public final void a(String str) {
        byte b = this.a;
        u76 u76Var = this.b;
        switch (b) {
            case 0:
                if (!TextUtils.isEmpty(str)) {
                    ixb ixbVar = new ixb();
                    ixbVar.url = str;
                    u76Var.c(ixbVar);
                    break;
                }
                break;
            default:
                if (!TextUtils.isEmpty(str)) {
                    exb exbVar = new exb();
                    exbVar.copy_text = str;
                    u76Var.c(exbVar);
                    break;
                }
                break;
        }
    }

    @Override // yi9
    public final void run(long j) {
        kxb kxbVar = new kxb();
        kxbVar.user_id = j;
        this.b.c(kxbVar);
    }
}
