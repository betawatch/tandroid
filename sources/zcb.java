// default package

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zcb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ddb b;

    public /* synthetic */ zcb(ddb ddbVar, byte b) {
        this.a = b;
        this.b = ddbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        ddb ddbVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = ddbVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        break;
                    }
                }
                break;
            default:
                if (ddbVar.T.getVisibility() == 0 && (onClickListener = ddbVar.e0) != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
        }
    }
}
