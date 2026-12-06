// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni2[] b;

    public /* synthetic */ xe(ni2[] ni2VarArr, byte b) {
        this.a = b;
        this.b = ni2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ni2[] ni2VarArr = this.b;
        switch (b) {
            case 0:
                ni2VarArr[((Integer) view.getTag()).intValue()].c(!ni2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                ni2VarArr[((Integer) view.getTag()).intValue()].c(!ni2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                ni2VarArr[((Integer) view.getTag()).intValue()].c(!ni2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                ni2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.s7;
                ni2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
