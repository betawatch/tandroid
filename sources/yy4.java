// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy4 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ yy4(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                eVar.showAsSheet((e) obj, bg0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.P2(l.longValue()), true);
                        break;
                    } else {
                        hl.d3(new zi6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
