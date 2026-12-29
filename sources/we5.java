// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class we5 extends d40 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Context I;
    public final /* synthetic */ KeyEvent.Callback J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ we5(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.H = b;
        this.J = callback;
        this.I = context2;
    }

    @Override // d40
    public final TextView a() {
        byte b = this.H;
        Context context = this.I;
        switch (b) {
            case 0:
                TextView textView = new TextView((LaunchActivity) context);
                sh4.w(textView, yle.Qg, null, 1, 20.0f);
                textView.setGravity(51);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setOnClickListener(new vh3(this, textView, (byte) 26));
                return textView;
            default:
                it6 it6Var = new it6(context);
                ane.X(it6Var, yle.Bj, ((w8a) this.J).R);
                it6Var.setTextSize(1, 12.0f);
                it6Var.setEllipsize(TextUtils.TruncateAt.END);
                it6Var.setSingleLine(true);
                it6Var.setPadding(nm.M(0.0f), 0, nm.M(0.0f), nm.M(0.0f));
                return it6Var;
        }
    }
}
