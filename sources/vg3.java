// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg3 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ vg3(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // xjf
    public final void a(Object obj) {
        ArrayList<mtb> arrayList;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                fh3 fh3Var = (fh3) ((View) obj);
                fh3Var.invalidate();
                fh3Var.H.setTextColor(i);
                break;
            default:
                umd umdVar = (umd) obj;
                if (umdVar != null && (arrayList = umdVar.groups) != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        mtb mtbVar = arrayList.get(i2);
                        i2++;
                        en.g(i).b(mtbVar.icon_emoji_id, null);
                    }
                    break;
                }
                break;
        }
    }
}
