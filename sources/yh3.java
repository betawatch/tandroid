// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh3 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ yh3(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // yjf
    public final void a(Object obj) {
        ArrayList<gwb> arrayList;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ii3 ii3Var = (ii3) ((View) obj);
                ii3Var.invalidate();
                ii3Var.H.setTextColor(i);
                break;
            default:
                pmd pmdVar = (pmd) obj;
                if (pmdVar != null && (arrayList = pmdVar.groups) != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        gwb gwbVar = arrayList.get(i2);
                        i2++;
                        en.g(i).b(gwbVar.icon_emoji_id, null);
                    }
                    break;
                }
                break;
        }
    }
}
