// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z63 extends dq6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ hse f;
    public final /* synthetic */ vre[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z63(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, hse hseVar, vre[] vreVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = hseVar;
        this.h = vreVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        bwe.X(textView, ave.d5, null);
        qp8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((rf6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, g2i.d(-1, -1.0f, (rf6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        bwe.X(textView2, ave.h5, null);
        qp8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((rf6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, g2i.d(-2, -1.0f, (rf6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        i01 i01Var = new i01(activity);
        this.c = i01Var;
        i01Var.setReportChanges(true);
        i01Var.setDelegate(new ej4(this, (byte) 15));
        i01Var.setImportantForAccessibility(2);
        addView(i01Var, g2i.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(i01Var.getSeekBarAccessibilityDelegate());
    }
}
