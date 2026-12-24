// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xcd implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f81 b;
    public final /* synthetic */ i01 c;
    public final /* synthetic */ h8c d;

    public /* synthetic */ xcd(f81 f81Var, i01 i01Var, h8c h8cVar, byte b) {
        this.a = b;
        this.b = f81Var;
        this.c = i01Var;
        this.d = h8cVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        h8c h8cVar = this.d;
        i01 i01Var = this.c;
        f81 f81Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                f81Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new d61(i01Var.H, h8cVar).f0(str, false);
                    break;
                } else {
                    i01Var.dismiss();
                    break;
                }
            default:
                f81Var.setLoading(false);
                if (str == null) {
                    i01Var.dismiss();
                    break;
                } else {
                    new d61(i01Var.H, h8cVar).f0(str, false);
                    break;
                }
        }
    }
}
