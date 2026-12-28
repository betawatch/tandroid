// default package

import android.view.View;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z14 extends h3f {
    public final /* synthetic */ a24 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z14(a24 a24Var, String str) {
        super(str, (she) null);
        this.e = a24Var;
    }

    @Override // h3f, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        a24 a24Var = this.e;
        e24 e24Var = a24Var.y;
        Pattern pattern = e24.O1;
        gj7 w1 = gj7.w1(e24Var.a);
        String url = getURL();
        e24 e24Var2 = a24Var.y;
        w1.O3(url, e24Var2.l1, 1, null);
        e24Var2.C0();
        e24Var2.dismiss();
    }
}
