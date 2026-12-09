// default package

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ z2b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = d3bVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        break;
                    }
                }
                break;
            default:
                if (d3bVar.Q.getVisibility() == 0 && (onClickListener = d3bVar.b0) != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
        }
    }
}
