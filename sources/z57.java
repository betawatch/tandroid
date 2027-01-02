// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z57 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z57(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = z;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.b;
        FrameLayout frameLayout = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                f67 f67Var = (f67) frameLayout;
                Context context = (Context) obj3;
                j67 j67Var = (j67) obj2;
                j67 j67Var2 = (j67) obj;
                k67 k67Var = f67Var.g0;
                r57 r57Var = k67Var.d;
                if (!z) {
                    new d41(k67Var, k67Var.J).Q(R.raw.star_premium_2, 36, pm.S2(md6.M0(2131750501, null), -1, 0, new x57(f67Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = r57Var.k;
                    r57Var.k = !z2;
                    k67Var.y = false;
                    if (z2) {
                        r57Var.l = false;
                        if (j67Var != null) {
                            j67Var.a(false, true);
                        }
                    }
                    j67Var2.a(r57Var.k, true);
                    f67Var.i();
                    f67Var.l(true);
                    break;
                }
            default:
                hxc hxcVar = (hxc) obj3;
                btc btcVar = (btc) obj2;
                uv5 uv5Var = (uv5) obj;
                cfa cfaVar = ((uv8) frameLayout).a;
                if (z) {
                    cfaVar.e.k(hxcVar.collection_id, btcVar);
                    d41.b0(cfaVar.a).R(vci.b(btcVar.gift), pm.X2(md6.a0(null, null, 2131749914, bta.t1(btcVar.gift), hxcVar.title))).j();
                } else {
                    dva dvaVar = cfaVar.e;
                    int i = hxcVar.collection_id;
                    dvaVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(btcVar);
                    dvaVar.a(i, arrayList);
                    d41.b0(cfaVar.a).R(vci.b(btcVar.gift), pm.X2(md6.a0(null, null, 2131750273, bta.t1(btcVar.gift), hxcVar.title))).j();
                }
                uv5Var.v();
                cfaVar.r();
                break;
        }
    }
}
