// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x66 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ j66 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ x66(LaunchActivity launchActivity, j66 j66Var, int i, x2d x2dVar, lkd lkdVar, String str, String str2, String str3) {
        this.a = (byte) 0;
        this.b = launchActivity;
        this.d = j66Var;
        this.c = i;
        this.i = x2dVar;
        this.e = lkdVar;
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                nm.h3(new ez1(this.b, this.d, tLObject, this.c, (x2d) obj5, (lkd) obj4, (String) obj3, (String) obj2, (String) obj, (byte) 2));
                break;
            case 1:
                int[] iArr = (int[]) obj5;
                lkd lkdVar = (lkd) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                x2d x2dVar = (x2d) tLObject;
                LaunchActivity launchActivity = this.b;
                j66 j66Var = this.d;
                if (x2dVar == null) {
                    nm.h3(new oz5((Object) launchActivity, (Object) j66Var, (Object) tL_error, (byte) 9));
                    break;
                } else {
                    wkd wkdVar = new wkd();
                    int i = this.c;
                    iArr[0] = ConnectionsManager.getInstance(i).sendRequest(wkdVar, new x66(launchActivity, j66Var, i, x2dVar, lkdVar, str2, str3, str4));
                    break;
                }
            default:
                String str6 = LaunchActivity.I1;
                nm.h3(new ez1(this.b, tLObject, (int[]) obj5, this.c, this.d, (Integer) obj4, (Integer) obj3, (Long) obj2, (Integer) obj, (byte) 3));
                break;
        }
    }

    public /* synthetic */ x66(LaunchActivity launchActivity, int[] iArr, int i, j66 j66Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.i = iArr;
        this.c = i;
        this.d = j66Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }
}
