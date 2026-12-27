// default package

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ydb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ceb b;

    public /* synthetic */ ydb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = cebVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        break;
                    }
                }
                break;
            default:
                if (cebVar.T.getVisibility() == 0 && (onClickListener = cebVar.e0) != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
        }
    }
}
