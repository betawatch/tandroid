// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class z46 implements p98 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vba b;

    public /* synthetic */ z46(vba vbaVar, byte b) {
        this.a = b;
        this.b = vbaVar;
    }

    @Override // p98
    public final void d(int i) {
        byte b = this.a;
        vba vbaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    vbaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    vbaVar.run();
                    break;
                }
                break;
        }
    }
}
