// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class y46 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vba b;

    public /* synthetic */ y46(vba vbaVar, byte b) {
        this.a = b;
        this.b = vbaVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        vba vbaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (vbaVar != null && "paid".equals(str)) {
                    vbaVar.run();
                    break;
                }
                break;
            default:
                if (vbaVar != null && "paid".equals(str)) {
                    vbaVar.run();
                    break;
                }
                break;
        }
    }
}
