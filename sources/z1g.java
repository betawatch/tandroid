// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class z1g implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f2g b;

    public /* synthetic */ z1g(f2g f2gVar, byte b) {
        this.a = b;
        this.b = f2gVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        f2g f2gVar = this.b;
        switch (b) {
            case 0:
                f2gVar.n0((xjf) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    w31 I = d41.b0(f2gVar).I(R.raw.contact_check, md6.M0(2131742533, null), md6.M0(2131742531, null));
                    I.j = 5000;
                    I.j();
                    f2gVar.a.j3.O(true);
                    break;
                } else {
                    d41.b0(f2gVar).g0(str, false);
                    break;
                }
            default:
                f2gVar.k0((Boolean) obj);
                break;
        }
    }
}
