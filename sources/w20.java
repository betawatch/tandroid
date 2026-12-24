// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class w20 extends ue1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tw7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w20(tw7 tw7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = tw7Var;
    }

    @Override // ue1
    public final void c(boolean z) {
        byte b = this.b;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                p30 p30Var = (p30) tw7Var;
                p30Var.updateColors();
                oj2 oj2Var = p30Var.D1;
                if (oj2Var != null) {
                    oj2Var.a(gp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) tw7Var;
                c8 c8Var = photoViewer.G0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                ctc ctcVar = photoViewer.G2;
                if (ctcVar != null) {
                    ctcVar.s0(gp.w() || photoViewer.r);
                }
                oj2 oj2Var2 = photoViewer.x0;
                if (oj2Var2 != null) {
                    oj2Var2.a(gp.w());
                    break;
                }
                break;
        }
    }
}
