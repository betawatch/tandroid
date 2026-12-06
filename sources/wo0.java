// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo0 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp0 b;

    public /* synthetic */ wo0(dp0 dp0Var, byte b) {
        this.a = b;
        this.b = dp0Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        dp0 dp0Var = this.b;
        switch (b) {
            case 0:
                dp0Var.dismiss();
                ul.f3(new uo0(dp0Var, (byte) 2), 220L);
                break;
            case 1:
                dp0Var.h2.b(false);
                bo0.j(dp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                dp0Var.e2 = dp0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                dp0Var.a1(true, true);
                dp0Var.Z0(true);
                break;
            case 3:
                dp0Var.dismiss();
                ul.f3(new uo0(dp0Var, b2), 220L);
                break;
            case 4:
                dp0Var.h2.b(false);
                bo0.j(dp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = dp0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                dp0Var.a1(true, true);
                break;
            default:
                dp0Var.h2.b(false);
                bo0.j(dp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
