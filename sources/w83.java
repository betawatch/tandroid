// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class w83 extends tr6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ wtb f;
    public final /* synthetic */ ktb[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, wtb wtbVar, ktb[] ktbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = wtbVar;
        this.h = ktbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        lxb.X(textView, nwb.j5, null);
        js8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((kh6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, k1f.d(-1, -1.0f, (kh6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        lxb.X(textView2, nwb.n5, null);
        js8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((kh6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, k1f.d(-2, -1.0f, (kh6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        k01 k01Var = new k01(activity);
        this.c = k01Var;
        k01Var.setReportChanges(true);
        k01Var.setDelegate(new wr3(this, (byte) 18));
        k01Var.setImportantForAccessibility(2);
        addView(k01Var, k1f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(k01Var.getSeekBarAccessibilityDelegate());
    }
}
