// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class wgb extends ClickableSpan {
    public final /* synthetic */ d01[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public wgb(d01[] d01VarArr, Context context, boolean z) {
        this.a = d01VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        f31.u(this.b, oo6.M0(this.c ? 2131744380 : 2131744377, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
