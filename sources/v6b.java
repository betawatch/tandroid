// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v6b extends ClickableSpan {
    public final /* synthetic */ vy0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public v6b(vy0[] vy0VarArr, Context context, boolean z) {
        this.a = vy0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        v11.u(this.b, kh6.M0(this.c ? 2131744517 : 2131744514, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
