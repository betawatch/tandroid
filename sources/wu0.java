// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu0 implements yjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wu0(int i, long j, ibd ibdVar, yjf yjfVar) {
        this.d = yjfVar;
        this.e = ibdVar;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yjf
    public final void a(Object obj) {
        String str;
        iqb iqbVar;
        byte b = this.a;
        int i = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                l6f l6fVar = (l6f) obj3;
                jl3 jl3Var = (jl3) obj2;
                Boolean bool = (Boolean) obj;
                if (l6fVar != null) {
                    l6fVar.finishFragment();
                    jl3Var.removeSelfFromStack();
                } else {
                    jl3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
                        str = iif.l(b2);
                        iqbVar = b2;
                    } else {
                        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            iqbVar = O0;
                        } else {
                            str = O0.title;
                            iqbVar = O0;
                        }
                    }
                    j41 b0 = j41.b0(T);
                    SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, bool.booleanValue() ? 2131752931 : 2131752930, str));
                    b0.getClass();
                    b0.V(Arrays.asList(iqbVar), X2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                yjf yjfVar = (yjf) obj3;
                ibd ibdVar = (ibd) obj2;
                e4g e4gVar = (e4g) obj;
                if (e4gVar == null) {
                    tq5 c = tq5.c(ibdVar.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.C1 = false;
                    Point point = pm.q;
                    imageReceiver.b0(c, (Math.min(point.x, point.y) / pm.p) + "_" + (Math.max(point.x, point.y) / pm.p) + "_f", null, ".jpg", ibdVar, 1);
                    imageReceiver.k1 = new eh((Object) yjfVar, this.b, this.c, (byte) 3);
                    sq5.z().J(imageReceiver, null);
                    break;
                } else {
                    yjfVar.a(e4gVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                idc idcVar = (idc) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    uy7.g(j);
                    uy7.d.remove(uy7.a(i, j));
                    uy7.c();
                    uy7.s(2131749432, idcVar.gift);
                    break;
                } else {
                    c41 G = uy7.h().G(R.raw.contact_check, 3, rf6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ wu0(l6f l6fVar, jl3 jl3Var, long j, int i) {
        this.d = l6fVar;
        this.e = jl3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ wu0(String str, long j, int i, idc idcVar) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = idcVar;
    }
}
