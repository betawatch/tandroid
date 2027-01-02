// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y91 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ fq7 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y91(n6f n6fVar, Context context, n6f n6fVar2) {
        super(context, n6fVar2, null, false, null);
        this.a1 = (byte) 2;
        this.b1 = n6fVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        fq7 fq7Var = this.b1;
        switch (b) {
            case 0:
                fa1 fa1Var = (fa1) fq7Var;
                fa1Var.L.j(fa1Var.M, i == 0, true);
                break;
            case 1:
                yga ygaVar = (yga) fq7Var;
                ygaVar.G0.j(ygaVar.H0, i == 0, true);
                break;
            default:
                n6f n6fVar = (n6f) fq7Var;
                n6fVar.Y0.j(n6fVar.J0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y91(fq7 fq7Var, Context context, e eVar, FrameLayout frameLayout, ave aveVar, byte b) {
        super(context, eVar, frameLayout, false, aveVar);
        this.a1 = b;
        this.b1 = fq7Var;
    }
}
