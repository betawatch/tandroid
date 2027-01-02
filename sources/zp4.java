// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp4 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ fq7 c;

    public /* synthetic */ zp4(fq7 fq7Var, float f, byte b) {
        this.a = b;
        this.c = fq7Var;
        this.b = f;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        fq7 fq7Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) fq7Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    break;
                }
                break;
            default:
                pm.h3(new qp6((sp6) fq7Var, (int) b50.B(((Float) obj).floatValue(), r3.c.size(), 100.0f, f), (byte) 1));
                break;
        }
    }
}
